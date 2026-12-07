function useIsPreview() {
  const useResult = closure_1_2().use(closure_1_3);
  const obj = { isPreview: useResult };
  HermesBuiltin.arraySpread(obj, useResult);
  return obj.isPreview;
}
