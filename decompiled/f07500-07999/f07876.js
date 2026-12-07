function wrap(arg0, arg1, arg2, arg3) {
  let tmp = arg1;
  if (!tmp) {
    tmp = closure_12;
  }
  let items = arg3;
  const obj1 = Object.create(tmp.prototype);
  const tmp4 = closure_20;
  if (!arg3) {
    items = [];
  }
  const obj = Object.create(tmp4.prototype);
  const items1 = [];
  items1[0] = { tryLoc: "root" };
  obj.tryEntries = items1;
  const item = items.forEach(closure_18, obj);
  obj.reset(true);
  closure_0 = arg0;
  closure_1 = arg2;
  closure_2 = obj;
  closure_3 = closure_7;
  const obj3 = { value: function invoke() { /* body not rendered: F10236 */ } };
  closure_2(obj1, "_invoke", obj3);
  return obj1;
}
