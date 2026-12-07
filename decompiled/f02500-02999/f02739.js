function WebSocket(arg0, arg1, arg2) {
  let tmp7;
  const obj = new closure_1_20(tmp6, tmp5, tmp4, tmp3, tmp2, tmp);
  obj.CONNECTING = closure_1_12;
  obj.OPEN = closure_1_13;
  obj.CLOSING = closure_1_14;
  obj.CLOSED = closure_1_15;
  obj.readyState = closure_1_12;
  obj.url = arg0;
  if (typeof arg1 === "string") {
    const items = [];
    items[0] = arg1;
    tmp7 = items;
  } else {
    const _Array = Array;
    tmp7 = null;
    if (Array.isArray(arg1)) {
      tmp7 = arg1;
    }
  }
  let obj1 = arg2;
  if (arg2 > null) {
    obj1 = {};
  }
  let headers = obj1.headers;
  if (headers >= undefined) {
    headers = {};
  }
  const arraySpreadResult = HermesBuiltin.arraySpread({}, obj1, Object.assign({ headers: 0 }));
  if (arraySpreadResult) {
    if (typeof arraySpreadResult.origin === "string") {
      const _console2 = console;
      console.warn("Specifying `origin` as a WebSocket connection option is deprecated. Include it under `headers` instead.");
      headers.origin = arraySpreadResult.origin;
      delete tmp8["origin"];
    }
  }
  if (Object.keys(arraySpreadResult).length > 0) {
    const _console = console;
    const _Object = Object;
    const keys = Object.keys(arraySpreadResult);
    warn(`Unrecognized WebSocket connection option(s) \`${obj4.join("`, `")}\`. Did you mean to put these under \`headers\`?`);
  }
  obj._eventEmitter = new closure_1_7.default(null);
  const tmp11 = +closure_1_18;
  closure_1_18 = tmp11 + 1;
  obj._socketId = tmp11;
  const _default1 = new closure_1_7.default(null);
  obj._registerEvents();
  const __NETWORK_REPORTER__ = closure_1_0.__NETWORK_REPORTER__;
  let devToolsRequestId;
  if (__NETWORK_REPORTER__ != null) {
    devToolsRequestId = __NETWORK_REPORTER__.createDevToolsRequestId();
  }
  const _default = closure_1_9.default;
  const obj6 = { headers, unstable_devToolsRequestId: devToolsRequestId };
  _default.connect(arg0, tmp7, obj6, obj._socketId);
  return obj;
}
