function useLoadedNavigation() {
  const navigation = closure_1_3.useNavigation();
  closure_129_0 = navigation;
  const useResult = closure_1_2().use(closure_1_3.NavigationContainerRefContext);
  closure_129_1 = useResult;
  closure_129_2 = closure_1_2().useRef(true);
  closure_129_3 = closure_1_2().useRef([]);
  const effect = closure_1_2().useEffect(function() { /* body not rendered: F9230 */ }, []);
  const items = [];
  items[0] = navigation;
  const callback = closure_1_2().useCallback(function() { /* body not rendered: F9231 */ }, items);
  closure_129_4 = callback;
  const items1 = [, ];
  items1[0] = callback;
  items1[1] = useResult;
  const effect1 = closure_1_2().useEffect(() => { /* body not rendered: F9232 */ }, items1);
  const items2 = [, ];
  items2[0] = callback;
  items2[1] = useResult;
  return closure_1_2().useCallback(function() { /* body not rendered: F9233 */ }, items2);
}
