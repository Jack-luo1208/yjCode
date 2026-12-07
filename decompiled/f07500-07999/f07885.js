function resetTryEntry(arg0) {
  const tmp = arg0.completion || {};
  tmp.type = "normal";
  delete tmp["arg"];
  arg0.completion = tmp;
}
