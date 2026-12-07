function themeFor(arg0) {
  let obj4;
  const obj = { mode: arg0, colors: null, space: closure_1_2, radius: closure_1_3, font: closure_1_4, shadow: null };
  obj.colors = arg0 === "light" ? closure_1_0 : closure_1_1;
  if (arg0 === "light") {
    const obj1 = { shadowColor: "#101828", shadowOpacity: 0.06, shadowRadius: 24, shadowOffset: null, elevation: 2 };
    obj1.shadowOffset = { width: 0, height: 8 };
    obj4 = obj1;
  } else {
    obj4 = { shadowColor: "#000000", shadowOpacity: 0.35, shadowRadius: 18, shadowOffset: null, elevation: 3 };
    obj4.shadowOffset = { width: 0, height: 6 };
  }
  obj.shadow = obj4;
  return obj;
}
