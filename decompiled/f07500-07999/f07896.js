function f7896(arg0, arg1, arg2, arg3, arg4) {
  let tmp4;
  let _Promise = arg4;
  if (arg4 >= undefined) {
    _Promise = Promise;
  }
  const tmp2 = closure_16;
  if (!arg1) {
    tmp4 = closure_12;
  } else {
    tmp4 = arg1;
  }
  let items = arg3;
  const obj1 = Object.create(tmp4.prototype);
  const tmp6 = closure_20;
  if (!arg3) {
    items = [];
  }
  const obj = Object.create(tmp6.prototype);
  const items1 = [];
  items1[0] = { tryLoc: "root" };
  obj.tryEntries = items1;
  const item = items.forEach(closure_18, obj);
  obj.reset(true);
  closure_0 = arg0;
  closure_1 = arg2;
  closure_2 = obj;
  closure_3 = closure_7;
  const obj4 = { value: function invoke() { /* body not rendered: F10236 */ } };
  closure_2(obj1, "_invoke", obj4);
  const iter = Object.create(tmp2.prototype);
  closure_130_0 = obj1;
  closure_130_1 = _Promise;
  closure_130_2 = undefined;
  const obj5 = { value: function enqueue() { /* body not rendered: F10235 */ } };
  closure_2(iter, "_invoke", obj5);
  closure_129_0 = iter;
  let nextPromise = iter;
  if (!closure_0.isGeneratorFunction(arg1)) {
    const nextResult = iter.next();
    nextPromise = nextResult.then(() => { /* body not rendered: F10238 */ });
  }
  return nextPromise;
}
