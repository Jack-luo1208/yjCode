function f10974(arg0) {
  const items = [];
  HermesBuiltin.applyArguments(arg0, 0);
  closure_129_0 = items;
  function _loop2() { /* body not rendered: F11196 */ }
  const iter = closure_1_15.overwrites[Symbol.iterator]();
  while (iter < undefined) {
    let _loop2Result = _loop2(iter.next());
    continue;
  }
  const iter2 = closure_1_15.adds[Symbol.iterator]();
  const nextResult = iter2.next();
  while (iter2 < undefined) {
    let obj = { id: null, name: null, content: null, enabled: true, version: 1, updatedAt: null };
    let _Date = Date;
    let str = Date.now();
    let tmp4 = closure_129_0;
    let _HermesInternal = HermesInternal;
    obj.id = "r_" + str.toString(36) + "_" + closure_129_0.length;
    ({ name: obj.name, content: obj.content } = nextResult);
    let _Date2 = Date;
    let self = this;
    let self2 = this;
    let date = new Date();
    let tmp5 = date;
    obj.updatedAt = date.toISOString();
    let items1 = [];
    items1[0] = obj;
    let tmp6 = closure_129_0;
    let tmp7 = items1;
    let num = 1;
    let applyArgumentsResult1 = HermesBuiltin.applyArguments(closure_129_0, 1);
    closure_129_0 = items1;
    continue;
  }
  return closure_129_0;
}
