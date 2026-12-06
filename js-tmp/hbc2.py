import struct
d=open('bundle.bin','rb').read()
print('bytes8-64:', d[8:64].hex(' '))
v,=struct.unpack_from('<I',d,8); print('version',v)
h=d[12:32]; print('sha1',h.hex())
fs,fc,sc,bi,re_,sid,seg,cjs,fsrc,voff,flags=struct.unpack_from('<11I',d,32)
print('fileSize',fs,'functions',fc,'strings',sc,'bigint',bi,'regexp',re_,'stringID',sid,'segment',seg,'cjsModule',cjs,'funcSrc',fsrc,'voff',voff,'flags',hex(flags))
print('header ends at', 32+11*4)
