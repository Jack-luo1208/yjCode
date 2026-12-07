function _export(arg0, arg1) {
  for (const key10005 in arg1) {
    let tmp = key10005;
    let _Object = Object;
    let obj = { enumerable: true, get: null };
    let _Object2 = Object;
    obj.get = Object.getOwnPropertyDescriptor(arg1, key10005).get;
    let definePropertyResult = defineProperty(arg0, key10005, obj);
    continue;
  }
}
