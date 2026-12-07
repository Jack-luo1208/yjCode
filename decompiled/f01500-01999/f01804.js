function AssetSourceResolver(arg0, arg1, arg2) {
  const obj = Object.create(new.target.prototype);
  obj.serverUrl = arg0;
  obj.jsbundleUrl = arg1;
  obj.asset = arg2;
  return obj;
}
