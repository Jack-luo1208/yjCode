function sendRequest(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9) {
  const defaultResult = closure_1_1.default(arg4);
  if (defaultResult) {
    if (defaultResult.formData) {
      const formData = defaultResult.formData;
      defaultResult.formData = formData.map(function() { /* body not rendered: F7923 */ });
    }
  }
  const tmp3 = +closure_1_3;
  closure_1_3 = tmp3 + 1;
  const __NETWORK_REPORTER__ = closure_1_0.__NETWORK_REPORTER__;
  let devToolsRequestId;
  if (__NETWORK_REPORTER__ != null) {
    devToolsRequestId = __NETWORK_REPORTER__.createDevToolsRequestId();
  }
  const items = [];
  const sendRequest = closure_1_2.default.sendRequest;
  const _default = closure_1_2.default;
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
}
