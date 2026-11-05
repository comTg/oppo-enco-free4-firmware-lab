import Foundation
import CoreAudio

func address(_ selector:AudioObjectPropertySelector,_ scope:AudioObjectPropertyScope=kAudioObjectPropertyScopeGlobal)->AudioObjectPropertyAddress {
    AudioObjectPropertyAddress(mSelector:selector,mScope:scope,mElement:kAudioObjectPropertyElementMain)
}
func number(_ object:AudioObjectID,_ selector:AudioObjectPropertySelector)->UInt32? {
    var a=address(selector),v:UInt32=0,size:UInt32=4
    return AudioObjectGetPropertyData(object,&a,0,nil,&size,&v)==0 ? v : nil
}
func string(_ object:AudioObjectID,_ selector:AudioObjectPropertySelector)->String? {
    var a=address(selector);var size=UInt32(MemoryLayout<CFString?>.size)
    let p=UnsafeMutablePointer<CFString?>.allocate(capacity:1);p.initialize(to:nil);defer { p.deinitialize(count:1);p.deallocate() }
    guard AudioObjectGetPropertyData(object,&a,0,nil,&size,p)==0 else { return nil }
    return p.pointee as String?
}
func devices()->[AudioObjectID] {
    var a=address(kAudioHardwarePropertyDevices),size:UInt32=0
    guard AudioObjectGetPropertyDataSize(AudioObjectID(kAudioObjectSystemObject),&a,0,nil,&size)==0 else { return [] }
    var ids=[AudioObjectID](repeating:0,count:Int(size)/4)
    let result=ids.withUnsafeMutableBytes { AudioObjectGetPropertyData(AudioObjectID(kAudioObjectSystemObject),&a,0,nil,&size,$0.baseAddress!) }
    return result==0 ? ids : []
}
func hasOutput(_ id:AudioObjectID)->Bool {
    var a=address(kAudioDevicePropertyStreams,kAudioDevicePropertyScopeOutput),size:UInt32=0
    return AudioObjectGetPropertyDataSize(id,&a,0,nil,&size)==0 && size>0
}
let system=AudioObjectID(kAudioObjectSystemObject)
let roles:[(String,AudioObjectPropertySelector)]=[("default_output",kAudioHardwarePropertyDefaultOutputDevice),("system_output",kAudioHardwarePropertyDefaultSystemOutputDevice)]
func set(_ selector:AudioObjectPropertySelector,_ id:AudioObjectID)throws {
    var a=address(selector),v=id
    let result=AudioObjectSetPropertyData(system,&a,0,nil,4,&v)
    if result != 0 { throw NSError(domain:"CoreAudio",code:Int(result)) }
}
func output(_ value:Any)throws { let data=try JSONSerialization.data(withJSONObject:value,options:[.prettyPrinted,.sortedKeys]);print(String(data:data,encoding:.utf8)!) }
guard CommandLine.arguments.count==3 else { fatalError("Use speaker|restore|status state.json") }
let operation=CommandLine.arguments[1],url=URL(fileURLWithPath:CommandLine.arguments[2]),ids=devices()
if operation=="speaker" {
    guard !FileManager.default.fileExists(atPath:url.path) else { fatalError("Refusing to overwrite original audio route") }
    guard let speaker=ids.first(where:{number($0,kAudioDevicePropertyTransportType)==kAudioDeviceTransportTypeBuiltIn && hasOutput($0)}),let speakerUID=string(speaker,kAudioDevicePropertyDeviceUID) else { fatalError("No unambiguous built-in speaker") }
    var saved:[String:String]=["temporary_speaker_uid":speakerUID]
    for (key,selector) in roles { guard let id=number(system,selector),let uid=string(id,kAudioDevicePropertyDeviceUID) else { fatalError("Cannot save original output") };saved[key]=uid }
    try JSONSerialization.data(withJSONObject:saved,options:[.prettyPrinted,.sortedKeys]).write(to:url,options:.atomic)
    for (_,selector) in roles { try set(selector,speaker) }
    try output(["operation":"speaker","saved":saved,"speaker_id":speaker])
} else if operation=="restore" {
    let saved=try JSONSerialization.jsonObject(with:Data(contentsOf:url)) as! [String:String]
    var report:[String:String]=[:]
    for (key,selector) in roles {
        guard let current=number(system,selector),let currentUID=string(current,kAudioDevicePropertyDeviceUID) else { report[key]="unavailable";continue }
        if currentUID==saved[key] { report[key]="already_original";continue }
        guard currentUID==saved["temporary_speaker_uid"] else { report[key]="preserved_concurrent_route_change";continue }
        guard let id=ids.first(where:{string($0,kAudioDevicePropertyDeviceUID)==saved[key]}) else { report[key]="original_device_currently_unavailable";continue }
        try set(selector,id);report[key]="restored"
    }
    try output(["operation":"restore","result":report])
} else if operation=="status" {
    var report:[[String:Any]]=[]
    for id in ids { report.append(["id":id,"name":string(id,kAudioObjectPropertyName) ?? "","uid":string(id,kAudioDevicePropertyDeviceUID) ?? "","running":number(id,kAudioDevicePropertyDeviceIsRunningSomewhere) ?? 0,"has_output":hasOutput(id)]) }
    try output(report)
} else { fatalError("Unknown operation") }
