function f9335() {
  const obj = { state: closure_1_2, descriptors: closure_1_3, dimensions: closure_1_14, insets: null, style: null };
  const obj1 = {};
  const getTabBarHeight = closure_2_10.getTabBarHeight;
  HermesBuiltin.arraySpread(obj1, closure_2_6.SafeAreaProviderCompat.initialMetrics.insets);
  HermesBuiltin.arraySpread(obj1, closure_1_0.safeAreaInsets);
  obj.insets = obj1;
  obj.style = closure_1_3[closure_1_2.routes[closure_1_2.index].key].options.tabBarStyle;
  return getTabBarHeight(obj);
}
