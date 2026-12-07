function AnalyticsListeners(arg0) {
  const navigation = arg0.navigation;
  closure_0 = navigation;
  const screenId = arg0.screenId;
  closure_1 = screenId;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  const _default = closure_3().default;
  closure_2 = _default.useRef(false);
  const _default2 = closure_3().default;
  closure_3 = _default2.useRef(true);
  const currentRouteInfo = closure_6.useCurrentRouteInfo();
  closure_4 = currentRouteInfo;
  const isFocused = closure_19.useIsFocused();
  closure_5 = isFocused;
  const _default3 = closure_3().default;
  closure_6 = _default3.useEffectEvent(() => { /* body not rendered: F9262 */ });
  const effect = closure_3().useEffect(function() { /* body not rendered: F9263 */ }, []);
  let params;
  const useEffect = closure_3().useEffect;
  if (currentRouteInfo != null) {
    params = currentRouteInfo.params;
  }
  const items = [, , , ];
  items[0] = params;
  let pathname;
  if (currentRouteInfo != null) {
    pathname = currentRouteInfo.pathname;
  }
  items[1] = pathname;
  let segments;
  if (currentRouteInfo != null) {
    segments = currentRouteInfo.segments;
  }
  items[2] = segments;
  items[3] = screenId;
  const effect1 = useEffect(() => { /* body not rendered: F9264 */ }, items);
  const items1 = [, , , , ];
  items1[0] = isFocused;
  let pathname1;
  const useEffect2 = closure_3().useEffect;
  if (currentRouteInfo != null) {
    pathname1 = currentRouteInfo.pathname;
  }
  items1[1] = pathname1;
  let params1;
  if (currentRouteInfo != null) {
    params1 = currentRouteInfo.params;
  }
  items1[2] = params1;
  let segments1;
  if (currentRouteInfo != null) {
    segments1 = currentRouteInfo.segments;
  }
  items1[3] = segments1;
  items1[4] = screenId;
  const effect2 = useEffect2(function() { /* body not rendered: F9265 */ }, items1);
  const items2 = [, , , , ];
  items2[0] = navigation;
  let pathname2;
  const useEffect3 = closure_3().useEffect;
  if (currentRouteInfo != null) {
    pathname2 = currentRouteInfo.pathname;
  }
  items2[1] = pathname2;
  let params2;
  if (currentRouteInfo != null) {
    params2 = currentRouteInfo.params;
  }
  items2[2] = params2;
  let segments2;
  if (currentRouteInfo != null) {
    segments2 = currentRouteInfo.segments;
  }
  items2[3] = segments2;
  items2[4] = screenId;
  const effect3 = useEffect3(() => { /* body not rendered: F9266 */ }, items2);
  return null;
}
