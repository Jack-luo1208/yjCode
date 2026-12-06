import struct
d=open('bundle.bin','rb').read()
# dump around the transition into string data
seg=d[0x4a000:0x4b900]
print('region 0x4a000-0x4b900, showing u32 runs that look like (off,len)')
for i in range(0,len(seg)-8,8):
    o,l=struct.unpack_from('<II',seg,i)
    if 0<o<0x220000 and 0<l<400:
        print(hex(0x4a000+i), 'off',hex(o),'len',l)
