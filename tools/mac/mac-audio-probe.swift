import Foundation
import CoreAudio
import IOBluetooth

func addr(_ selector: AudioObjectPropertySelector) -> AudioObjectPropertyAddress {
    AudioObjectPropertyAddress(mSelector: selector,mScope:kAudioObjectPropertyScopeGlobal,mElement:kAudioObjectPropertyElementMain)
}
func list(_ object: AudioObjectID,_ selector: AudioObjectPropertySelector) -> [AudioObjectID] {
    var a=addr(selector); var size:UInt32=0
    guard AudioObjectGetPropertyDataSize(object,&a,0,nil,&size)==0 else { return [] }
    var ids=[AudioObjectID](repeating:0,count:Int(size)/MemoryLayout<AudioObjectID>.size)
    let result=ids.withUnsafeMutableBytes { AudioObjectGetPropertyData(object,&a,0,nil,&size,$0.baseAddress!) }
    return result==0 ? ids : []
}
func number(_ object:AudioObjectID,_ selector:AudioObjectPropertySelector)->UInt32? {
    var a=addr(selector); var value:UInt32=0; var size:UInt32=4
    return AudioObjectGetPropertyData(object,&a,0,nil,&size,&value)==0 ? value : nil
}
func name(_ object:AudioObjectID)->String {
    var a=addr(kAudioObjectPropertyName); var size=UInt32(MemoryLayout<CFString?>.size); var text:CFString?=nil
    if AudioObjectGetPropertyData(object,&a,0,nil,&size,&text)==0 { return text as String? ?? "" }; return ""
}
var results:[[String:Any]]=[]
for id in list(AudioObjectID(kAudioObjectSystemObject),kAudioHardwarePropertyDevices) {
    results.append(["kind":"device","id":id,"name":name(id),"running_somewhere":number(id,kAudioDevicePropertyDeviceIsRunningSomewhere) as Any])
}
for id in list(AudioObjectID(kAudioObjectSystemObject),kAudioHardwarePropertyProcessObjectList) {
    if number(id,kAudioProcessPropertyIsRunning)==1 {
        results.append(["kind":"process","id":id,"pid":number(id,kAudioProcessPropertyPID) as Any,"input_running":number(id,kAudioProcessPropertyIsRunningInput) as Any,"output_running":number(id,kAudioProcessPropertyIsRunningOutput) as Any])
    }
}
if let device=IOBluetoothDevice(addressString:"88-92-cc-e5-a3-c9") {
    results.append(["kind":"target_bluetooth","name":device.name ?? "","connected":device.isConnected()])
}
if let data=try? JSONSerialization.data(withJSONObject:results,options:[.prettyPrinted,.sortedKeys]) { print(String(data:data,encoding:.utf8)!) }
