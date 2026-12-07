function useTheme() {
  const useResult = closure_1_2().use(closure_1_3.ThemeContext);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find a theme. Is your component inside NavigationContainer or does it have a theme?");
    throw error;
  } else {
    return useResult;
  }
}
