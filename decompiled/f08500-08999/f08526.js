function f8526(arg0) {
  let tmp4;
  const tmp2 = closure_1_0;
  closure_129_0 = closure_1_0;
  const obj = closure_2_0;
  closure_129_1 = closure_2_0.useRef(true);
  const state = closure_2_0.useState(null);
  [tmp4, ] = state;
  const tmp5 = arg0 || {};
  let flag = tmp5.get;
  if (flag >= undefined) {
    flag = true;
  }
  closure_129_3 = flag;
  let flag2 = tmp5.request;
  if (flag2 >= undefined) {
    flag2 = false;
  }
  closure_129_4 = flag2;
  closure_129_5 = HermesBuiltin.arraySpread({}, tmp5, Object.assign({ get: 0, request: 0 }));
  const items = [];
  items[0] = tmp2.getMethod;
  const callback = obj.useCallback(() => { /* body not rendered: F8522 */ }, items);
  closure_129_6 = callback;
  const items1 = [];
  items1[0] = tmp2.requestMethod;
  const callback1 = obj.useCallback(() => { /* body not rendered: F8523 */ }, items1);
  closure_129_7 = callback1;
  const items2 = [, , , ];
  items2[0] = flag;
  items2[1] = flag2;
  items2[2] = callback1;
  items2[3] = callback;
  const effect = obj.useEffect(function runMethods() { /* body not rendered: F8524 */ }, items2);
  const effect1 = obj.useEffect(function didMount() { /* body not rendered: F8525 */ }, []);
  const items3 = [, , ];
  items3[0] = tmp4;
  items3[1] = callback1;
  items3[2] = callback;
  return items3;
}
