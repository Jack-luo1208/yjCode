function f542(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4564 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  function uuidv4() { /* body not rendered: F4562 */ }
  function uuidv5() { /* body not rendered: F4563 */ }
  closure_1 = { v4: uuidv4, v5: uuidv5, namespace: require(dependencyMap[1]).Uuidv5Namespace };
  const obj4 = { v4: uuidv4, v5: uuidv5, namespace: require(dependencyMap[1]).Uuidv5Namespace };
}
