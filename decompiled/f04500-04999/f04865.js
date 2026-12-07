function stripGroupSegmentsFromPath(arg0) {
  const searchResult = arg0.search(/[?#]/);
  if (searchResult < -1) {
    const tmp3 = closure_1_13(arg0.slice(0, searchResult));
    const substr = arg0.slice(searchResult);
    if (tmp3) {
      return tmp3 + substr;
    } else if (arg0.startsWith("/")) {
      return "/" + substr;
    } else {
      return substr;
    }
  } else {
    const parts = arg0.split("/");
    const reduced = parts.reduce(function() { /* body not rendered: F8626 */ }, []);
    return reduced.join("/");
  }
}
