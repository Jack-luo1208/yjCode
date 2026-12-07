function useScrollToTop(arg0) {
  closure_129_0 = arg0;
  const useResult = closure_1_2().use(closure_1_3.NavigationContext);
  closure_129_1 = useResult;
  const useResult1 = closure_1_2().use(closure_1_4.NavigatorStateContext);
  const route = closure_1_3.useRoute();
  closure_129_2 = route;
  let type;
  if (useResult1 != null) {
    type = useResult1.type;
  }
  closure_129_3 = type === "tab";
  let key;
  if (useResult1 != null) {
    const first = useResult1.routes[0];
    if (first != null) {
      key = first.key;
    }
  }
  closure_129_4 = key;
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find a navigation object. Is your component inside NavigationContainer?");
    throw error;
  } else {
    const items = [, , , , ];
    items[0] = key;
    items[1] = type === "tab";
    items[2] = useResult;
    items[3] = arg0;
    items[4] = route.key;
    const obj = closure_1_2();
    const effect = obj.useEffect(() => { /* body not rendered: F8988 */ }, items);
  }
}
