from pathlib import Path
p=Path(__file__).with_name('inventory.py');s=p.read_text();g={'__file__':str(p)}
exec(s[:s.index('names=')]+s[s.index('def litnote'):],g)
for lo,hi,n in [(0xb5300,0xb5980,'flash-ota-storage'),(0xaf3f0,0xaf940,'version-and-crc-readers'),(0xc7700,0xc7b00,'validation-crc-reader'),(0xc7b00,0xca800,'ota-control'),(0xca800,0xcb500,'ota-dispatch-tail'),(0xca500,0xca800,'upgrade-finish'),(0xf6900,0xf6b40,'watchdog'),(0x130500,0x131200,'nv-record-init')]:g['dump'](lo,hi,n)
