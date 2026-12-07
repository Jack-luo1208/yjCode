function NativeStackView(arg0) {
  let isPreloaded;
  const state = arg0.state;
  closure_0 = state;
  const descriptors = arg0.descriptors;
  closure_1 = descriptors;
  ({ emit: closure_2, pop: closure_3, isPreloaded } = arg0);
  closure_4 = isPreloaded;
  const isRemovalPrevented = arg0.isRemovalPrevented;
  closure_5 = isRemovalPrevented;
  const unstable_nativeProps = arg0.unstable_nativeProps;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  const colors = closure_10.useTheme().colors;
  closure_6 = closure_15.useDismissedRouteError(state, isPreloaded).setNextDismissedKey;
  const useResult = closure_3().use(closure_11.ScreenPresentationContext);
  let tmp3 = useResult === "formSheet";
  if (!tmp3) {
    tmp3 = useResult === "transparentModal";
  }
  if (!tmp3) {
    tmp3 = useResult === "containedTransparentModal";
  }
  const invalidPreventRemoveError = closure_16.useInvalidPreventRemoveError(descriptors, isRemovalPrevented);
  const routes = state.routes;
  const found = routes.filter(() => { /* body not rendered: F8996 */ });
  closure_7 = found;
  closure_8 = closure_13.getModalRouteKeys(found, descriptors);
  closure_9 = found.findIndex(() => { /* body not rendered: F8997 */ });
  const jsx = closure_2().jsx;
  const SafeAreaProviderCompat = closure_9.SafeAreaProviderCompat;
  const jsx2 = closure_2().jsx;
  let tmp5;
  const ScreenStack = closure_6().ScreenStack;
  if (!tmp3) {
    const obj1 = { backgroundColor: null };
    obj1.backgroundColor = colors.background;
    tmp5 = obj1;
  }
  const obj5 = { children: null };
  const obj6 = { nativeContainerStyle: tmp5, style: closure_24.container };
  HermesBuiltin.arraySpread(obj6, unstable_nativeProps);
  const routes1 = state.routes;
  obj6.children = routes1.map(function() { /* body not rendered: F8998 */ });
  obj5.children = jsx2(ScreenStack, obj6);
  return jsx(SafeAreaProviderCompat, obj5);
}
