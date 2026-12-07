function NavigationActivityProvider(arg0) {
  let activityDisabled;
  let activityThreshold;
  let children;
  ({ activityThreshold, activityDisabled, children } = arg0);
  let tmp3;
  const useResult = closure_1_3().use(closure_1_5);
  const jsx = closure_1_2().jsx;
  const tmp = closure_1_5;
  if (!activityDisabled) {
    tmp3 = useResult;
  }
  const obj = { value: tmp3, children: closure_1_2().jsx(closure_1_4, { value: activityThreshold, children }) };
  return jsx(tmp, obj);
}
