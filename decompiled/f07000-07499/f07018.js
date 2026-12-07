function useNavigationTreeReportEvents(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  const obj = closure_2();
  const useResult = obj.use(closure_6.GlobalRemovalEventEmitterRegistryContext);
  closure_3 = useResult;
  const useRef = closure_2().useRef;
  const tmp2 = closure_2();
  const set = new Set();
  closure_4 = useRef(set);
  const items = [, , , ];
  items[0] = arg2;
  items[1] = arg1;
  items[2] = useResult;
  items[3] = arg0;
  const clientLayoutEffect = closure_4.useClientLayoutEffect(function() { /* body not rendered: F9679 */ }, items);
}
