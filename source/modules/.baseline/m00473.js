module.exports = function f475(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4346 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(469);
  const _module1 = require(474);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp4 = obj1;
  } else {
    tmp4 = _module1;
  }
  class VirtualRowLayout {
    constructor(global) {
      obj = { children: null };
      items = [, ];
      ({ children: arr[0], spacer: arr[1] } = global);
      obj.children = items;
      return closure_1_0.jsxs(closure_1_0.Fragment, obj);
    }
  }
  const _module2 = require(50);
  closure_0 = require(227);
  closure_1 = _module.createVirtualCollectionView(VirtualRowLayout, tmp4.default);
}
