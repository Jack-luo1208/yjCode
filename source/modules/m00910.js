module.exports = function f912(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function EmptyRoute() {

  const routeNode = closure_3.useRouteNode();
  const jsx = closure_2().jsx;
  let contextKey;
  const ToastWrapper = closure_4.ToastWrapper;
  const jsx2 = closure_2().jsx;
  const Toast = closure_4.Toast;
  if (routeNode != null) {
    contextKey = routeNode.contextKey;
  }
  const obj = { children: jsx2(Toast, { warning: true, filename: contextKey, children: "Missing default export" }) };
  return jsx(ToastWrapper, obj);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "EmptyRoute", obj);
  closure_3 = require(612);
  closure_4 = require(911);
}
