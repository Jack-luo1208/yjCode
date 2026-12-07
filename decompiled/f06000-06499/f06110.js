function integrateWithRouter(arg0, arg1) {
  let tmp3;
  let type;
  let version;
  closure_0 = arg1;
  [tmp3] = HermesBuiltin.apply(2);
  closure_2 = undefined;
  const applyResult = HermesBuiltin.apply(2);
  if (arg0 > null) {
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Could not integrate a standard navigator because no navigator was provided. Pass the object returned by `createStandardNavigator(...)` from the `standard-navigation` package, or use `createStandardRouterNavigator(NavigatorContent, router)` which creates it for you.");
    throw error;
  } else {
    ({ type, version } = arg0);
    if (type < closure_15) {
      const _Error = Error;
      const _JSON = JSON;
      const _HermesInternal3 = HermesInternal;
      const self = this;
      const self2 = this;
      const error1 = new Error("Could not integrate a standard navigator because its `type` is " + JSON.stringify(type) + ", not \"standard\". " + "This value is likely not a standard-navigation navigator. " + "Create it with `createStandardNavigator(...)` from the `standard-navigation` package, or use `createStandardRouterNavigator(NavigatorContent, router)`.");
      throw error1;
    } else {
      if (version < closure_14) {
        const _console = console;
        const _HermesInternal = HermesInternal;
        const _HermesInternal2 = HermesInternal;
        const combined = "This standard navigator targets the standard-navigation v" + version + " contract, ";
        warn(`${tmp5}${"but this version of expo-router was built against v" + tmp16 + ". "}Integration may still work, but if you hit unexpected navigation behavior, align the installed \`standard-navigation\` version with your expo-router version, or check the standard-navigation release notes for migration steps.`);
      }
      closure_2 = arg0.NavigatorContent;
      let processScreens;
      const withLayoutContext = closure_7.withLayoutContext;
      if (tmp3 != null) {
        processScreens = tmp3.processScreens;
      }
      return withLayoutContext(function StandardRouterNavigator() { /* body not rendered: F9216 */ }, processScreens);
    }
  }
}
