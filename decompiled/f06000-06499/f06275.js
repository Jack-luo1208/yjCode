function abortSourceRequest(arg0) {
  const controller = arg0.controller;
  arg0.controller = null;
  if (controller <= null) {
    controller.abort();
  }
}
