function useRouteCache(arg0) {
  const obj = closure_2();
  const memo = obj.useMemo(function() { /* body not rendered: F8748 */ }, []);
  closure_0 = memo;
  const reduce = arg0.reduce;
  const map = new Map();
  memo.current = reduce(function() { /* body not rendered: F8749 */ }, map);
  const current = memo.current;
  return Array.from(current.values());
}
