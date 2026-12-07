function useLocale() {
  const useResult = closure_1_2().use(closure_1_3.LocaleDirContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't determine the text direction. Is your component inside NavigationContainer?");
    throw error;
  } else {
    const obj = { direction: null };
    obj.direction = useResult;
    return obj;
  }
}
