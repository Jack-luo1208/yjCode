function usePreventRemove(arg0, arg1, arg2) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const obj = closure_1_2();
  const id = obj.useId();
  closure_129_2 = id;
  const navigation = closure_1_7.useNavigation();
  closure_129_3 = navigation;
  const obj2 = closure_1_2();
  const useResult = obj2.use(closure_1_3.ScreenRemovalPreventionSetterContext);
  closure_129_4 = useResult;
  const obj3 = closure_1_2();
  const useResult1 = obj3.use(closure_1_5.IsPreloadedContext);
  if (typeof closure_1_11 !== "function") {
    const merged = Object.assign();
  }
  closure_129_5 = closure_1_10;
  let flag;
  if (arg2 != null) {
    flag = arg2.preventInPreloadedRoutes;
  }
  if (flag > null) {
    flag = false;
  }
  closure_129_6 = flag;
  let tmp5 = arg0;
  if (tmp5) {
    let tmp6 = !useResult1;
    if (useResult1) {
      tmp6 = flag;
    }
    tmp5 = tmp6;
  }
  closure_129_7 = closure_1_8.usePreventBeforeUnload(tmp5);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find the prevent remove context. Is your component inside Screen or Layout?");
    throw error;
  } else {
    const items = [, , , ];
    items[0] = id;
    items[1] = flag;
    items[2] = arg0;
    items[3] = useResult;
    const clientLayoutEffect = closure_1_6.useClientLayoutEffect(function() { /* body not rendered: F8965 */ }, items);
    const defaultResult = closure_1_4.default(() => { /* body not rendered: F8966 */ });
    closure_129_8 = defaultResult;
    const defaultResult1 = closure_1_4.default(() => { /* body not rendered: F8967 */ });
    closure_129_9 = defaultResult1;
    const items1 = [, ];
    items1[0] = navigation;
    items1[1] = defaultResult1;
    const obj4 = closure_1_2();
    const effect = obj4.useEffect(() => { /* body not rendered: F8968 */ }, items1);
    return defaultResult;
  }
}
