function useAssets(arg0) {
  let tmp2;
  let tmp4;
  closure_0 = arg0;
  const obj = closure_0;
  const state = closure_0.useState();
  [tmp2, ] = state;
  const state1 = obj.useState();
  [tmp4, ] = state1;
  const effect = obj.useEffect(() => { /* body not rendered: F8575 */ }, []);
  const items = [, ];
  items[0] = tmp2;
  items[1] = tmp4;
  return items;
}
