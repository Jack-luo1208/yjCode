function f11282(arg0) {
  let tmp3 = arg0;
  if (arg0.name >= closure_1_0.name) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.content = tmp2.content;
    obj.version = arg0.version + 1;
    const _Date = Date;
    const self = this;
    const self2 = this;
    const date = new Date();
    obj.updatedAt = date.toISOString();
    tmp3 = obj;
  }
  return tmp3;
}
