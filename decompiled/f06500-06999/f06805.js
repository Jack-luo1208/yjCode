function useNavigationTreeReducer(arg0) {
  let initialState;
  let linking;
  let redirects;
  let registry;
  let routeNode;
  let routesWithRemovalPrevented;
  let tmp11;
  let tmp13;
  let tmp2;
  let tmp3;
  let tmp5;
  let tmp6;
  ({ registry, routesWithRemovalPrevented } = arg0);
  ({ initialState, routeNode } = arg0);
  if (routesWithRemovalPrevented >= undefined) {
    routesWithRemovalPrevented = closure_23;
  }
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  ({ linking, redirects } = arg0);
  const obj = closure_3();
  closure_0 = { registry, routesWithRemovalPrevented, routeNode, linking, redirects, browserHistoryIdPrefix: "" + closure_16 + ":" + obj.useId() };
  const obj1 = { registry, routesWithRemovalPrevented, routeNode, linking, redirects, browserHistoryIdPrefix: "" + closure_16 + ":" + obj.useId() };
  const obj3 = closure_3();
  const reducer = obj3.useReducer(function() { /* body not rendered: F9557 */ }, initialState, function() { /* body not rendered: F9558 */ });
  [tmp2, tmp3] = reducer;
  const obj4 = closure_3();
  const state = obj4.useState(registry);
  [tmp5, tmp6] = state;
  if (tmp5 < registry) {
    tmp6(registry);
    const iter = tmp5[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp28 = nextResult;
      [tmp11, tmp13] = nextResult;
      let tmp14 = tmp10;
      if (!registry.has(tmp11)) {
        let tmp15 = tmp12;
        if (tmp13.routeNode) {
          let obj10 = { type: "NAVIGATOR_UNMOUNTED", stateKey: null, routeNode: null };
          let tmp16 = tmp10;
          obj10.stateKey = tmp11;
          let tmp17 = tmp12;
          obj10.routeNode = tmp13.routeNode;
          let tmp3Result = tmp3(obj10);
        }
      }
      continue;
    }
  }
  const defaultResult = closure_8.default(function() { /* body not rendered: F9559 */ });
  const defaultResult1 = closure_8.default(() => { /* body not rendered: F9560 */ });
  const defaultResult2 = closure_8.default(function() { /* body not rendered: F9561 */ });
  const defaultResult3 = closure_8.default(() => { /* body not rendered: F9562 */ });
  const obj6 = closure_3();
  closure_3 = obj6.useEffectEvent(() => { /* body not rendered: F9563 */ });
  const deferred = tmp2.deferred;
  let missing;
  if (deferred != null) {
    missing = deferred.missing;
  }
  closure_4 = missing;
  const items = [];
  items[0] = missing;
  const obj7 = closure_3();
  const effect = obj7.useEffect(() => { /* body not rendered: F9564 */ }, items);
  const items1 = [];
  items1[0] = tmp2.state;
  const obj8 = closure_3();
  const insertionEffect = obj8.useInsertionEffect(function() { /* body not rendered: F9565 */ }, items1);
  return { state: tmp2.state, isWaitingForLayouts: tmp2.deferred !== undefined, report: tmp2.report, consumeReportEvents: defaultResult2, resetNavigator: defaultResult1, handleAction: defaultResult, processIntent: defaultResult3 };
}
