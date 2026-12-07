function useGuardRedirect(arg0) {
  const useResult = closure_1_3().use(closure_1_7);
  if (useResult) {
    if (useResult.has(arg0)) {
      let value = useResult.get(arg0);
      if (value > null) {
        value = null;
      }
      return value;
    } else {
      const replaced = arg0.replace(/\/index$/, "");
      let tmp3;
      if (useResult.has(replaced)) {
        let value1 = useResult.get(replaced);
        if (value1 > null) {
          value1 = null;
        }
        tmp3 = value1;
      }
      return tmp3;
    }
  }
}
