function useEdgeInsetApplication(arg0, arg1, arg2, arg3, arg4) {
  let bottomDisabled;
  let leftDisabled;
  let rightDisabled;
  const context = closure_1_0.useContext(closure_1_2);
  const topAlreadyApplied = context.topAlreadyApplied;
  closure_129_0 = topAlreadyApplied;
  ({ leftDisabled, rightDisabled, bottomDisabled } = context);
  const experiment = closure_1_1.featureFlags.experiment;
  let flag;
  const obj = closure_1_0;
  if (experiment != null) {
    flag = experiment.androidLegacyTopInsetBehavior;
  }
  if (flag > null) {
    flag = false;
  }
  let tmp2 = flag;
  if (!tmp2) {
    tmp2 = !topAlreadyApplied && arg0;
    const tmp3 = !topAlreadyApplied && arg0;
  }
  closure_129_1 = tmp2;
  let tmp4 = tmp2;
  if (tmp4) {
    tmp4 = !arg1;
  }
  if (!leftDisabled) {
    leftDisabled = arg2;
  }
  closure_129_2 = leftDisabled;
  if (!rightDisabled) {
    rightDisabled = arg3;
  }
  closure_129_3 = rightDisabled;
  if (!bottomDisabled) {
    bottomDisabled = arg4;
  }
  closure_129_4 = bottomDisabled;
  const items = [, , , , ];
  items[0] = topAlreadyApplied;
  items[1] = tmp2;
  items[2] = leftDisabled;
  items[3] = rightDisabled;
  items[4] = bottomDisabled;
  const obj1 = { appliesTopInset: tmp4, consumeLeftInset: !leftDisabled, consumeRightInset: !rightDisabled, consumeBottomInset: !bottomDisabled, useLegacyBehavior: flag, nextContextValue: obj.useMemo(function() { /* body not rendered: F9022 */ }, items) };
  return obj1;
}
