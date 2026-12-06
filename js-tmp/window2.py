import struct
d=open('bundle.bin','rb').read()
print('--- bytes around 0x4b800-0x4b920 (before providers.fetchModels) ---')
seg=d[0x4b800:0x4b920]
for i in range(0,len(seg),16):
    o,l=struct.unpack_from('<II',seg,i)
    print(hex(0x4b800+i), seg[i:i+16].hex(' '), '|', o, l)
