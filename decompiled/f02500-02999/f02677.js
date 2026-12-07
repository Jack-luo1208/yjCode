function createFromOptions(arg0) {
  closure_1_4.register(arg0.blobId);
  const _Object = Object;
  let data = arg0;
  const obj1 = Object.create(closure_1_3.prototype);
  if (arg0.__collector > null) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    let result = null;
    const obj2 = closure_1_0;
    if (closure_1_0.__blobCollectorProvider != null) {
      result = obj2.__blobCollectorProvider(tmp8);
    }
    obj.__collector = result;
    data = obj;
  }
  return assign(obj1, { data });
}
