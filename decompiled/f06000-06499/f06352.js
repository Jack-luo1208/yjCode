function useIsKeyboardShown() {
  let tmp2;
  const obj = closure_2();
  const state = obj.useState(false);
  [tmp2, ] = state;
  const obj2 = closure_2();
  const effect = obj2.useEffect(() => { /* body not rendered: F9324 */ }, []);
  return tmp2;
}
