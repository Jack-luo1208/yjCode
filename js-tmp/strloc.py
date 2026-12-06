d=open('bundle.bin','rb').read()
targets=['测试并获取模型','拉取模型列表','models.pull','providers.fetchModels','chat.send','models.title']
for t in targets:
    u16=t.encode('utf-16le'); a16=t.encode('utf-16be'); asc=t.encode('ascii','ignore')
    def first(b):
        i=d.find(b); return hex(i) if i>=0 else None
    print(repr(t), 'u16le=',first(u16),'u16be=',first(a16),'ascii=',first(asc))
