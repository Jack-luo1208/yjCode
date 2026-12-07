function useDismissedRouteError(arg0, arg1) {
  let tmp2;
  let tmp3;
  closure_129_0 = arg1;
  const obj = closure_1_2();
  const state = obj.useState(null);
  [tmp2, tmp3] = state;
  const routes = arg0.routes;
  const found = routes.filter(function() { /* body not rendered: F9173 */ });
  let tmp4 = null;
  if (tmp2) {
    const found1 = found.find(() => { /* body not rendered: F9174 */ });
    let name;
    if (found1 != null) {
      name = found1.name;
    }
    tmp4 = name;
  }
  closure_129_2 = tmp4;
  const items = [];
  items[0] = tmp4;
  const obj2 = closure_1_2();
  const effect = obj2.useEffect(() => { /* body not rendered: F9175 */ }, items);
  return { setNextDismissedKey };
}
