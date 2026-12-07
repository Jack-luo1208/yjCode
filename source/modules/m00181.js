module.exports = function f183(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp7;
  let tmp9;
  closure_0 = global;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(182);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(47);
  const _module2 = require(183);
  if (!_module2) {
    const obj5 = { default: null };
    obj5.default = _module2;
    tmp7 = obj5;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  const _module3 = require(187);
  if (!_module3) {
    const obj6 = { default: null };
    obj6.default = _module3;
    tmp9 = obj6;
  } else {
    tmp9 = _module3;
  }
  closure_2 = tmp9;
  closure_3 = 1;
  closure_4 = new tmp4.default(null);
  closure_5 = { addListener() {
  var arg0, arg1, arg2;

  return closure_4.addListener(arg0, arg1, arg2);

}, sendRequest() {
  var arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9;

  const defaultResult = closure_1.default(arg4);
  if (defaultResult) {
    if (defaultResult.formData) {
      const formData = defaultResult.formData;
      defaultResult.formData = formData.map(function() { /* body not rendered: F7923 */ });
    }
  }
  const tmp3 = +closure_3;
  closure_3 = tmp3 + 1;
  const __NETWORK_REPORTER__ = closure_0.__NETWORK_REPORTER__;
  let devToolsRequestId;
  if (__NETWORK_REPORTER__ != null) {
    devToolsRequestId = __NETWORK_REPORTER__.createDevToolsRequestId();
  }
  const items = [];
  const sendRequest = closure_2.default.sendRequest;
  const _default = closure_2.default;
  for (const key10026 in arg3) {
    let tmp8 = key10026;
    let items1 = [, ];
    items1[0] = key10026;
    items1[1] = arg3[key10026];
    let arr1 = items.push(items1);
    continue;
  }
  const obj = {};
  HermesBuiltin.arraySpread(obj, defaultResult);
  obj.trackingName = arg1;
  obj.devToolsRequestId = devToolsRequestId;
  sendRequest(arg0, arg2, tmp3, items, obj, arg5, arg6, arg7, arg9);
  arg8(tmp3);

}, abortRequest() {
  var arg0;

  const _default = closure_2.default;
  _default.abortRequest(arg0);

}, clearCookies() {
  var arg0;

  const _default = closure_2.default;
  _default.clearCookies(arg0);

} };
  const _default = new tmp4.default(null);
}
