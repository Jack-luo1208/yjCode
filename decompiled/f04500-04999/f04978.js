function RemovalEventEmitterRegistryProvider(arg0) {
  closure_129_0 = undefined;
  const children = arg0.children;
  const useRef = closure_1_3().useRef;
  const tmp = closure_1_3();
  const map = new Map();
  closure_129_0 = useRef(map);
  const memo = closure_1_3().useMemo(() => { /* body not rendered: F8672 */ }, []);
  return closure_1_2().jsx(closure_1_9.Provider, { value: memo, children });
}
