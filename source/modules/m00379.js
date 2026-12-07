module.exports = function f381(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "VirtualizedListContext", obj);
  exports.VirtualizedListContextResetter = function VirtualizedListContextResetter() {
  var arg0;

  const obj = { value: null, children: arg0.children };
  return closure_1.jsx(closure_2.Provider, obj);

};
  exports.VirtualizedListContextProvider = function VirtualizedListContextProvider() {
  var arg0;

  const value = arg0.value;
  closure_129_0 = value;
  const items = [, , , , ];
  ({ getScrollMetrics: arr[0], horizontal: arr[1], getOutermostParentListRef: arr[2], registerAsNestedChild: arr[3], unregisterAsNestedChild: arr[4] } = value);
  const obj = { value: closure_0.useMemo(function() {

  return { cellKey: null, getScrollMetrics: closure_0.getScrollMetrics, horizontal: closure_0.horizontal, getOutermostParentListRef: closure_0.getOutermostParentListRef, registerAsNestedChild: closure_0.registerAsNestedChild, unregisterAsNestedChild: closure_0.unregisterAsNestedChild };

}, items), children: arg0.children };
  return closure_1.jsx(closure_2.Provider, obj);

};
  exports.VirtualizedListCellContextProvider = function VirtualizedListCellContextProvider() {
  var arg0;

  const cellKey = arg0.cellKey;
  closure_129_0 = cellKey;
  closure_129_1 = undefined;
  const children = arg0.children;
  const context = closure_0.useContext(closure_2);
  closure_129_1 = context;
  const items = [, ];
  items[0] = context;
  items[1] = cellKey;
  const obj = { value: closure_0.useMemo(() => {

  const tmp2 = closure_1;
  let tmp3 = null;
  if (closure_1 != null) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, tmp2);
    obj.cellKey = closure_0;
    tmp3 = obj;
  }
  return tmp3;

}, items), children };
  return closure_1.jsx(closure_2.Provider, obj);

};
  const _module = require(50);
  closure_0 = _module;
  closure_1 = require(227);
  closure_2 = _module.createContext(null);
}
