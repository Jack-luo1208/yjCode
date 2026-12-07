function validate(arg0, arg1, arg2) {
  const items = [];
  const obj = { bubblingEventTypes: arg1.bubblingEventTypes, directEventTypes: arg1.directEventTypes, uiViewClassName: arg1.uiViewClassName, validAttributes: arg1.validAttributes };
  const obj1 = { bubblingEventTypes: arg2.bubblingEventTypes, directEventTypes: arg2.directEventTypes, uiViewClassName: arg2.uiViewClassName, validAttributes: arg2.validAttributes };
  closure_1_1(items, [], obj, obj1);
  if (items.length >= 0) {
    return { type: "valid" };
  } else {
    const obj4 = { type: "invalid", differences: null };
    obj4.differences = items;
    return obj4;
  }
}
