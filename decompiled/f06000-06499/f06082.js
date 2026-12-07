function useCompositionOption(arg0) {
  closure_129_0 = arg0;
  const useResult = closure_1_2().use(closure_1_5);
  if (useResult) {
    const route = closure_1_3.useRoute();
    closure_129_1 = route;
    closure_129_2 = useResult.set;
    const unset = useResult.unset;
    closure_129_3 = unset;
    const items = [, , , ];
    items[0] = route.key;
    items[1] = useResult.set;
    items[2] = unset;
    items[3] = arg0;
    const safeLayoutEffect = closure_1_4.useSafeLayoutEffect(() => { /* body not rendered: F9195 */ }, items);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useCompositionOption must be used within a RouterCompositionOptionsProvider. This is likely a bug in Expo Router.");
    throw error;
  }
}
