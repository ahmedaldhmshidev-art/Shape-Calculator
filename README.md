# حاسبة الأشكال | Shape Calculator

<div dir="rtl">

## نظرة عامة

تطبيق <span dir="ltr">Android</span> بسيط وسريع لحساب مساحة **المثلث** و**المستطيل**، يضم واجهة رئيسية لاختيار الشكل الهندسي وعرض النتيجة مباشرة في <span dir="ltr">`MainActivity`</span> بعد إتمام الحساب.

يبرز التطبيق أساليب مختلفة للتفاعل وتمرير البيانات بين مكونات <span dir="ltr">Android</span>، مع دعم كامل للغتين **العربية** و**الإنجليزية** واستخدام <span dir="ltr">View Binding</span> للتعامل الآمن مع عناصر الواجهة.

---

## المزايا الرئيسية

- اختيار الشكل المراد حساب مساحته (**المثلث** أو **المستطيل**) من الواجهة الرئيسية.
- حساب مساحة المثلث عبر نافذة حوارية (<span dir="ltr">`DialogFragment`</span>).
- حساب مساحة المستطيل عبر شاشة مستقلة (<span dir="ltr">`Activity`</span>) وتمرير البيانات باستخدام <span dir="ltr">`Intent`</span>.
- عرض النتيجة النهائية مباشرة داخل <span dir="ltr">`MainActivity`</span> فور الحساب.
- دعم اللغتين **العربية** و**الإنجليزية**.
- استخدام <span dir="ltr">View Binding</span> لتقليل الأخطاء المرتبطة بالوصول إلى عناصر الواجهة.

---

## آلية عمل التطبيق

1. يفتح المستخدم <span dir="ltr">`MainActivity`</span> ويختار الشكل الهندسي المطلوب (**المثلث** أو **المستطيل**).
2. **في حال اختيار المثلث:** يُفتح <span dir="ltr">`DialogFragment`</span> لإدخال أبعاد المثلث وحساب المساحة ثم إرجاع النتيجة وعرضها في <span dir="ltr">`MainActivity`</span>.
3. **في حال اختيار المستطيل:** يتم الانتقال إلى <span dir="ltr">`Activity`</span> مخصصة لحساب مساحة المستطيل وإرسال البيانات/النتيجة باستخدام <span dir="ltr">`Intent`</span> ليتم عرضها في <span dir="ltr">`MainActivity`</span>.

---

## التقنيات والمفاهيم المستخدمة

- <span dir="ltr">Android SDK</span>
- <span dir="ltr">View Binding</span>
- <span dir="ltr">`Activity`</span> و<span dir="ltr">`Intent`</span> لنقل البيانات
- <span dir="ltr">`DialogFragment`</span> لحساب مساحة المثلث
- دعم تعدد اللغات (<span dir="ltr">Localization</span>: العربية والإنجليزية)

---

## حالة المشروع

مشروع تدريبي مكتمل لتطبيق مفاهيم الواجهات، التنقل وتمرير البيانات بين <span dir="ltr">Activities</span> و<span dir="ltr">DialogFragments</span>، واستخدام <span dir="ltr">View Binding</span> ودعم اللغتين العربية والإنجليزية.

</div>

---

<div dir="ltr">

## Overview

**Shape Calculator** is a lightweight Android application for calculating the area of a **triangle** and a **rectangle**, featuring a main screen to select the shape and display the calculated result directly inside `MainActivity`.

It demonstrates different Android UI and data-passing approaches while supporting both **Arabic** and **English** and using **View Binding** for safe view access.

---

## Key Features

- Select the shape to calculate (**Triangle** or **Rectangle**) from the main screen.
- Calculate triangle area using a `DialogFragment`.
- Calculate rectangle area using a dedicated `Activity` with `Intent` data passing.
- Display the resulting area directly in `MainActivity` after calculation.
- Bilingual support for **Arabic** and **English**.
- Uses **View Binding** to safely interact with layout views.

---

## How It Works

1. The user opens `MainActivity` and chooses either **Triangle** or **Rectangle**.
2. **Triangle flow:** Opens a `DialogFragment` to enter inputs, compute the area, and display the result in `MainActivity`.
3. **Rectangle flow:** Launches a separate `Activity` using an `Intent` to handle inputs and pass data back/update the result displayed in `MainActivity`.

---

## Technologies & Concepts

- Android SDK
- View Binding
- `Activity` & `Intent` data transfer
- `DialogFragment` for triangle area calculation
- Bilingual localization (Arabic & English)

---

## Project Status

Completed Android practice project demonstrating UI navigation, data passing across `Activity` and `DialogFragment`, `View Binding`, and Arabic/English localization.

</div>
