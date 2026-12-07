function useLinking(arg0, arg1) {
  closure_0 = arg0;
  const prefixes = arg1.prefixes;
  closure_1 = prefixes;
  const filter = arg1.filter;
  closure_2 = filter;
  const config = arg1.config;
  closure_3 = config;
  let getInitialURL = arg1.getInitialURL;
  if (getInitialURL >= undefined) {
    getInitialURL = function getInitialURL() { /* body not rendered: F9686 */ };
  }
  closure_4 = getInitialURL;
  let subscribe = arg1.subscribe;
  if (subscribe >= undefined) {
    subscribe = function subscribe() { /* body not rendered: F9687 */ };
  }
  closure_5 = subscribe;
  let getStateFromPath = arg1.getStateFromPath;
  if (getStateFromPath >= undefined) {
    getStateFromPath = closure_9.getStateFromPath;
  }
  closure_6 = getStateFromPath;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  const useResult = closure_2().use(closure_6.RouterConfigContext);
  closure_7 = useResult;
  const enqueueRoutingIntent = closure_7.useEnqueueRoutingIntent();
  closure_8 = enqueueRoutingIntent;
  const effect = closure_2().useEffect(function() { /* body not rendered: F9688 */ }, []);
  closure_9 = closure_2().useEffectEvent(function() { /* body not rendered: F9689 */ });
  const items = [, , , , , ];
  items[0] = config;
  items[1] = filter;
  items[2] = getInitialURL;
  items[3] = getStateFromPath;
  items[4] = prefixes;
  items[5] = useResult;
  const callback = closure_2().useCallback(() => { /* body not rendered: F9690 */ }, items);
  const items1 = [, , , ];
  items1[0] = enqueueRoutingIntent;
  items1[1] = prefixes;
  items1[2] = arg0;
  items1[3] = subscribe;
  const effect1 = closure_2().useEffect(() => { /* body not rendered: F9691 */ }, items1);
  return { getInitialState: callback };
}
