package com.example.mind; // Твой пакет

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

import java.util.Calendar;
import java.util.Random;

public class QuoteWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId);
        }
    }

    public static void updateWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_quote);

        // Получаем имена авторов
        String[] authors = context.getResources().getStringArray(R.array.authors);

        // Считаем время (часы с начала года) для генерации случайного числа
        Calendar calendar = Calendar.getInstance();
        int dayOfYear = calendar.get(Calendar.DAY_OF_YEAR);
        int hourOfDay = calendar.get(Calendar.HOUR_OF_DAY);
        int totalHours = (dayOfYear * 24) + hourOfDay;

        Random random = new Random(totalHours);

        // 1. Случайно выбираем философа (0, 1 или 2)
        int authorIndex = random.nextInt(authors.length);
        String chosenAuthor = authors[authorIndex];

        // 2. Получаем массив цитат этого философа
        String[] quotesForAuthor;
        switch (authorIndex) {
            case 0:
                quotesForAuthor = context.getResources().getStringArray(R.array.quotes_aurelius);
                break;
            case 1:
                quotesForAuthor = context.getResources().getStringArray(R.array.quotes_seneca);
                break;
            case 2:
                quotesForAuthor = context.getResources().getStringArray(R.array.quotes_epictetus);
                break;
            default:
                quotesForAuthor = context.getResources().getStringArray(R.array.quotes_aurelius);
                break;
        }

        // 3. Случайно выбираем цитату из его списка
        int quoteIndex = random.nextInt(quotesForAuthor.length);
        String chosenQuote = quotesForAuthor[quoteIndex];

        // Устанавливаем текст
        views.setTextViewText(R.id.widget_quote_text, chosenQuote);
        views.setTextViewText(R.id.widget_author_text, "— " + chosenAuthor);

        // Открытие приложения при нажатии
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widget_quote_text, pendingIntent);

        appWidgetManager.updateAppWidget(appWidgetId, views);
    }
}