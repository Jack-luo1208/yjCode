import re
raw=open('hd.js','rb').read().decode('utf-8','replace')
for key in ('providers.fetchModels','providers.modelsHint','providers.selectAll','providers.save','providers.testOkModels','providers.modelsTitle'):
    idxs=[m.start() for m in re.finditer(re.escape(key),raw)]
    print(key, idxs)
