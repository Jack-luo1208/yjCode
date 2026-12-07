function resolveScheme(arg0) {
  const tmp = closure_1_1;
  const tmp2 = closure_1_0;
  if (closure_1_1.default.executionEnvironment < closure_1_0.ExecutionEnvironment.StoreClient) {
    if (!closure_1_6()) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("expo-linking needs access to the expo-constants manifest (app.json or app.config.js) to determine what URI scheme to use. Set up the manifest and rebuild: https://github.com/expo/expo/blob/main/packages/expo-constants/README.md");
      throw error;
    }
  }
  const arr = closure_1_4();
  const tmp7 = closure_1_5();
  if (arr.length) {
    if (tmp.default.executionEnvironment >= tmp2.ExecutionEnvironment.StoreClient) {
      if (arg0.scheme) {
        let hasItem;
        const obj2 = closure_1_3;
        if (closure_1_3 != null) {
          hasItem = obj2.includes(arg0.scheme);
        }
        if (hasItem) {
          return arg0.scheme;
        }
      }
      return "exp";
    } else {
      const items = [];
      items[HermesBuiltin.applyArguments(arr, 0)] = tmp7;
      const _Boolean2 = Boolean;
      const found = items.filter(Boolean);
      if (arg0.scheme) {
        return arg0.scheme;
      } else {
        if (tmp7) {
          if (!arr.length) {
            if (!arg0.isSilent) {
              const _console = console;
              const _HermesInternal = HermesInternal;
              console.warn("Linking requires a build-time setting `scheme` in the project's Expo config (app.config.js or app.json) for bare or production apps. Manually providing a `scheme` property can circumvent this warning. Using native app identifier as the scheme '" + tmp7 + "'. Learn more: " + closure_1_2);
              return tmp7;
            }
          }
        }
        const iter = arr[Symbol.iterator]();
        let nextResult;
        if (iter !== undefined) {
          nextResult = iter.next();
        }
        const items1 = [];
        let num2 = 0;
        if (iter !== undefined) {
          while (iter !== undefined) {
            items1[num2] = iter.next();
            num2 = num2 + 1;
            continue;
          }
        }
        if (nextResult) {
          if (items1.length) {
            if (!arg0.isSilent) {
              const _console2 = console;
              const items2 = [];
              items2[HermesBuiltin.applyArguments(items1, 0)] = tmp7;
              const _Boolean = Boolean;
              const found1 = items2.filter(Boolean);
              const _HermesInternal3 = HermesInternal;
              warn("Linking found multiple possible URI schemes in your Expo config.\nUsing '" + nextResult + "'. Ignoring: " + found1.join(", ") + ".\nProvide the preferred URI scheme to the Linking API.");
            }
          }
          return nextResult;
        } else {
          const _HermesInternal2 = HermesInternal;
          const _Error3 = Error;
          const self5 = this;
          const self6 = this;
          const error1 = new Error("Linking requires a build-time setting `scheme` in the project's Expo config (app.config.js or app.json) for bare or production apps. Manually providing a `scheme` property can circumvent this error. Learn more: " + closure_1_2);
          throw error1;
        }
      }
    }
  } else {
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error2 = new Error("Cannot make a deep link into a standalone app with no custom scheme defined");
    throw error2;
  }
}
