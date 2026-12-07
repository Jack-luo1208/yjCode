function useRegisterNavigator() {
  let tmp2;
  const obj = closure_3();
  const state = obj.useState(() => { /* body not rendered: F8958 */ });
  [tmp2] = state;
  const useResult = closure_3().use(closure_4.SingleNavigatorContext);
  closure_1 = useResult;
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't register the navigator. Have you wrapped your app with 'NavigationContainer'?\n\nThis can also happen if there are multiple copies of '@react-navigation' packages installed.");
    throw error;
  } else {
    const items = [, ];
    items[0] = useResult;
    items[1] = tmp2;
    const obj2 = closure_3();
    const effect = obj2.useEffect(() => { /* body not rendered: F8959 */ }, items);
  }
}
