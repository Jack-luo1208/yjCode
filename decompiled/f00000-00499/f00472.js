function f472(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4337 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp4 = obj1;
  } else {
    tmp4 = _module1;
  }
  class VirtualColumnLayout {
    constructor(arg0) {
      try {
        tmp = global;
      } catch (e) {
        tmp2 = closure_1_0;
        obj = { children: null };
        items = [, ];
        ({ children: arr[0], spacer: arr[1] } = global);
        obj.children = items;
        return closure_1_0.jsxs(closure_1_0.Fragment, obj);
      }
      return;
    }
  }
  const _module2 = require(dependencyMap[2]);
  closure_0 = require(dependencyMap[3]);
  closure_1 = _module.createVirtualCollectionView(VirtualColumnLayout, tmp4.default);
}
