function fromMetadata(arg0) {
  const hash = arg0.hash;
  const tmp = closure_1_9;
  const tmp2 = closure_1_9.byHash[hash];
  if (tmp2) {
    return tmp2;
  } else {
    const assetSource = closure_1_1.selectAssetSource(arg0);
    const size = { name: null, type: null, hash: null, uri: null, width: null, height: null };
    ({ name: obj.name, type: obj.type } = arg0);
    ({ hash: obj.hash, uri: obj.uri } = assetSource);
    ({ width: obj.width, height: obj.height } = arg0);
    const self = this;
    const tmp1 = new tmp(size);
    tmp.byHash[hash] = tmp1;
    return tmp1;
  }
}
