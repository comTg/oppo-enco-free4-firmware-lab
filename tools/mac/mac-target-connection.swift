import Foundation
import IOBluetooth
guard CommandLine.arguments.count==2, ["disconnect","connect","status"].contains(CommandLine.arguments[1]) else { fatalError("Use status/disconnect/connect") }
guard let d=IOBluetoothDevice(addressString:"88-92-cc-e5-a3-c9"), d.isPaired() else { fatalError("Expected paired Free4 missing") }
let op=CommandLine.arguments[1]
let before=d.isConnected()
var result:IOReturn=0
if op=="disconnect" { result=d.closeConnection() }
if op=="connect" { result=d.openConnection() }
let row:[String:Any] = ["utc":ISO8601DateFormatter().string(from:Date()),"operation":op,"address":d.addressString ?? "","name":d.name ?? "","was_connected":before,"result":result,"connected_immediate":d.isConnected()]
let data=try JSONSerialization.data(withJSONObject:row,options:[.sortedKeys]); print(String(data:data,encoding:.utf8)!)
