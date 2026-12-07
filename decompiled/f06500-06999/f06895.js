function useComposedRefs() {
  const applyResult = HermesBuiltin.apply(0);
  const items = [];
  const useCallback = closure_1_4.useCallback;
  HermesBuiltin.applyArguments(applyResult, 0);
  return useCallback(HermesBuiltin.applyWithNewTarget(items, undefined), applyResult);
}
