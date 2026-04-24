package ko.ch08

// ══════════════════════════════════════════════════════════════════
// 08장 공용 ADT — JSON 값.
//
// 9.9 JSON 파서 exercise 에서 쓰인다. 책 본문의 정의 그대로.
//   JNull                  null
//   JNumber(get: Double)   숫자
//   JString(get: String)   문자열
//   JBool(get: Boolean)    true/false
//   JArray(IndexedSeq)     배열
//   JObject(Map)           객체
// ══════════════════════════════════════════════════════════════════

enum JSON:
  case JNull
  case JNumber(get: Double)
  case JString(get: String)
  case JBool(get: Boolean)
  case JArray(get: IndexedSeq[JSON])
  case JObject(get: Map[String, JSON])
